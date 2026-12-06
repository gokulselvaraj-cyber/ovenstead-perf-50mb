export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Redemption {
  id: string;
  feeAmount: number;
  active: boolean;
  term?: number;
  reasonCode: string;
  amount: number;
  dueDate?: string;
  externalId: string;
  channel: string;
  customerId?: string;
  branchCode: string;
  score: number;
  limitAmount?: number;
  updatedAt: string;
  note: string;
  currency?: string;
  createdAt: string;
  status: string;
  priority?: number;
  productCode: string;
  expiryDate: string;
  riskBand?: string;
  reference: string;
  attempts: number;
  approvedBy?: string;
  effectiveDate: string;
  ratePercent: number;
  accountId?: string;
  region: string;
}
