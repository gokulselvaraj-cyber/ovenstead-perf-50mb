export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Document {
  id: string;
  active: boolean;
  approvedBy: string;
  status?: string;
  score: number;
  dueDate: string;
  limitAmount?: number;
  externalId: string;
  currency: string;
  riskBand?: string;
  term: number;
  updatedAt: string;
  channel?: string;
  attempts: number;
  customerId: string;
  feeAmount?: number;
  accountId: string;
  reasonCode: string;
  effectiveDate?: string;
  ratePercent: number;
  reference: string;
  branchCode?: string;
  amount: number;
  expiryDate: string;
  productCode?: string;
  note: string;
  createdAt: string;
  priority?: number;
  region: string;
}
