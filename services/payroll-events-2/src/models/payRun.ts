export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface PayRun {
  id: string;
  accountId: string;
  limitAmount: number;
  attempts?: number;
  dueDate: string;
  active: boolean;
  expiryDate?: string;
  branchCode: string;
  externalId: string;
  productCode?: string;
  note: string;
  effectiveDate: string;
  amount?: number;
  updatedAt: string;
  ratePercent: number;
  priority?: number;
  customerId: string;
  score: number;
  feeAmount?: number;
  approvedBy: string;
  status: string;
  reasonCode?: string;
  channel: string;
  createdAt: string;
  region?: string;
  currency: string;
  reference: string;
  riskBand?: string;
  term: number;
}
