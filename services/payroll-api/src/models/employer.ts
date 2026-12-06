export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Employer {
  id: string;
  limitAmount: number;
  expiryDate: string;
  score?: number;
  approvedBy: string;
  region: string;
  active?: boolean;
  term: number;
  updatedAt: string;
  reference?: string;
  priority: number;
  currency: string;
  status?: string;
  customerId: string;
  effectiveDate: string;
  productCode?: string;
  externalId: string;
  channel: string;
  attempts?: number;
  dueDate: string;
  note: string;
  riskBand?: string;
  branchCode: string;
  accountId: string;
  reasonCode?: string;
  createdAt: string;
  amount: number;
  feeAmount?: number;
  ratePercent: number;
}
