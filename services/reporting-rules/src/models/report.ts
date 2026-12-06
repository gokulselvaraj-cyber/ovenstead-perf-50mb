export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Report {
  id: string;
  term: number;
  attempts: number;
  dueDate?: string;
  active: boolean;
  ratePercent: number;
  status?: string;
  reasonCode: string;
  score: number;
  channel?: string;
  updatedAt: string;
  effectiveDate: string;
  branchCode?: string;
  productCode: string;
  limitAmount: number;
  riskBand?: string;
  accountId: string;
  region: string;
  customerId?: string;
  amount: number;
  priority: number;
  currency?: string;
  note: string;
  createdAt: string;
  externalId?: string;
  reference: string;
  feeAmount: number;
  expiryDate?: string;
  approvedBy: string;
}
