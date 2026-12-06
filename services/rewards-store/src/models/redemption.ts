export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Redemption {
  id: string;
  accountId: string;
  dueDate: string;
  updatedAt?: string;
  approvedBy: string;
  branchCode: string;
  externalId?: string;
  attempts: number;
  limitAmount: number;
  reference?: string;
  riskBand: string;
  reasonCode: string;
  currency?: string;
  channel: string;
  score: number;
  feeAmount?: number;
  amount: number;
  expiryDate: string;
  ratePercent?: number;
  customerId: string;
  effectiveDate: string;
  createdAt?: string;
  note: string;
  productCode: string;
  status?: string;
  region: string;
  active: boolean;
  priority?: number;
  term: number;
}
