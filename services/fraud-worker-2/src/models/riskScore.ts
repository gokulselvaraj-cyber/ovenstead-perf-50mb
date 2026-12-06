export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface RiskScore {
  id: string;
  note: string;
  accountId: string;
  term?: number;
  updatedAt: string;
  approvedBy: string;
  feeAmount?: number;
  createdAt: string;
  ratePercent: number;
  riskBand?: string;
  attempts: number;
  reference: string;
  active?: boolean;
  productCode: string;
  channel: string;
  priority?: number;
  currency: string;
  score: number;
  reasonCode?: string;
  dueDate: string;
  effectiveDate: string;
  status?: string;
  amount: number;
  expiryDate: string;
  branchCode?: string;
  externalId: string;
  region: string;
  customerId?: string;
  limitAmount: number;
}
